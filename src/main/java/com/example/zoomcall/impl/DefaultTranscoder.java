package com.example.zoomcall.impl;

import com.example.zoomcall.spi.Transcoder;

public class DefaultTranscoder implements Transcoder {
    @Override
    public String transcode(String videoMessage, int pixel) {
        return videoMessage;
    }
}
