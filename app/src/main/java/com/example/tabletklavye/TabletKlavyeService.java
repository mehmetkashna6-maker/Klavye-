package com.example.tabletklavye;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.inputmethod.EditorInfo;

public class TabletKlavyeService extends InputMethodService {
    @Override
    public View onCreateInputView() {
        return new KlavyeView(this);
    }
}

