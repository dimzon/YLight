package com.ylight.app.player;

/** What a DSP page section may ask from its hosting activity. */
interface DspPageHost {

    DspController dsp();

    /** Publish, coalescing rapid slider moves. */
    void publishThrottled();

    /** Publish immediately (end of a drag, switch/mode change). */
    void publishNow();

    /** Reload every section from the controller and refresh the chrome. */
    void syncFromController();

    /** Opens the document picker; the activity routes the result. */
    void openDocumentPicker(int requestCode);

    /** Reads IR/HRIR off the main thread and refreshes the matching status. */
    void loadAudioFileAsync(String uri, boolean impulseResponse);
}
