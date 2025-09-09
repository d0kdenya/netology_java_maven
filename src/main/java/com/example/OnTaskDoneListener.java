package com.example;

@FunctionalInterface
public interface OnTaskDoneListener {
    void onDone(String result);
}
