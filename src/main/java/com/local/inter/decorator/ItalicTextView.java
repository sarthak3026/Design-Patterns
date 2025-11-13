package com.local.inter.decorator;

public class ItalicTextView extends AbstractDecorator{
    ItalicTextView(TextView textView) {
        super(textView);
    }

    @Override
    public void render() {
        System.out.print("<i>");
        textView.render();
        System.out.print("</i>");
    }
}
