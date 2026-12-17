package com.ylight.app.player;

/** What a DSP page section may ask from its hosting activity. */
interface DspPageHost {

    DspController dsp();

    /** Publish, coalescing rapid slider moves. */
    void publishThrottled();

    /** Publish immediately (end of a drag, switch change). */
    void publishNow();

    void updateEnabledState();

    /** Opens the document picker; the activity routes the result. */
    void openDocumentPicker(int requestCode);

    /** Reads IR/HRIR off the main thread and refreshes the matching label. */
    void loadAudioFileAsync(String uri, boolean impulseResponse);

    /** Applies defaults to every section and publishes once. */
    void resetAll();
}
