package com.ylight.app.player;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/**
 * Feeds a smoothed head yaw into {@link DspController} from the rotation
 * vector sensor. The first event after {@link #start()} becomes the reference
 * ("looking straight"), so the user does not have to hold the device in a
 * particular orientation. Positive yaw means the head turned right.
 */
public final class HeadTracker implements SensorEventListener {

    private static final float SMOOTHING_SECONDS = 0.08f;

    private final SensorManager sensorManager;
    private final Sensor rotationVector;
    private final float[] rotationMatrix = new float[9];
    private final float[] orientation = new float[3];

    private boolean running;
    private float referenceYaw = Float.NaN;
    private float yawDeg;
    private long lastTimestampNs;

    public HeadTracker(Context context) {
        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        rotationVector = sensorManager == null ? null : pickSensor(sensorManager);
    }

    /** Best available yaw-capable orientation sensor. */
    private static Sensor pickSensor(SensorManager manager) {
        Sensor sensor = manager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR);
        if (sensor == null) {
            sensor = manager.getDefaultSensor(Sensor.TYPE_GAME_ROTATION_VECTOR);
        }
        if (sensor == null) {
            sensor = manager.getDefaultSensor(Sensor.TYPE_GEOMAGNETIC_ROTATION_VECTOR);
        }
        return sensor;
    }

    public boolean available() {
        return rotationVector != null;
    }

    public void start() {
        if (running || rotationVector == null) {
            return;
        }
        referenceYaw = Float.NaN;
        lastTimestampNs = 0;
        running = sensorManager.registerListener(this, rotationVector,
                SensorManager.SENSOR_DELAY_GAME);
    }

    public void stop() {
        if (!running) {
            return;
        }
        sensorManager.unregisterListener(this);
        running = false;
        yawDeg = 0f;
        com.ylight.app.AppWiring.dsp().setHeadYawDeg(0f);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        int type = event.sensor.getType();
        if (type != Sensor.TYPE_ROTATION_VECTOR
                && type != Sensor.TYPE_GAME_ROTATION_VECTOR
                && type != Sensor.TYPE_GEOMAGNETIC_ROTATION_VECTOR) {
            return;
        }
        SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values);
        SensorManager.getOrientation(rotationMatrix, orientation);
        float current = orientation[0];
        if (Float.isNaN(referenceYaw)) {
            referenceYaw = current;
        }
        float delta = current - referenceYaw;
        while (delta > Math.PI) {
            delta -= 2 * Math.PI;
        }
        while (delta < -Math.PI) {
            delta += 2 * Math.PI;
        }
        // Android azimuth grows counter-clockwise; we want right = positive.
        float target = (float) -Math.toDegrees(delta);
        target = Math.max(-80f, Math.min(80f, target));

        float dt = lastTimestampNs == 0
                ? 0.02f : (event.timestamp - lastTimestampNs) / 1e9f;
        lastTimestampNs = event.timestamp;
        dt = Math.max(0.001f, Math.min(0.1f, dt));
        float alpha = (float) (1.0 - Math.exp(-dt / SMOOTHING_SECONDS));
        yawDeg += alpha * (target - yawDeg);
        com.ylight.app.AppWiring.dsp().setHeadYawDeg(yawDeg);
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}
