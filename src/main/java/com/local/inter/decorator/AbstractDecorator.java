package com.local.inter.decorator;

abstract class AbstractDecorator implements TextView {
    protected final TextView textView;

    AbstractDecorator(TextView textView) {
        this.textView = textView;
    }
}
