package com.local.inter.decorator;

public class DecoratorMain {
    public static void main(String[] args) {
        TextView textView = new PlainTextView("Hello World!!!");
        textView.render();

        textView = new BoldTextView(textView);
        textView.render();
    }
}
