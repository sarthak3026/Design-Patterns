package com.local.inter.decorator;

public class BoldTextView extends AbstractDecorator {
    BoldTextView(TextView textView) {
        super(textView);
    }

    @Override
    public void render() {
        System.out.print("<b>");
        textView.render();
        System.out.print("</b>");
    }
}
