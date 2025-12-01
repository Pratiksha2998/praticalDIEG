package com.weekOne.praticalDIEG.Impl;

import org.springframework.stereotype.Component;

@Component("ChochalateS")
public class ChochSyrup implements Syrup{
    @Override
    public void getSyrupType() {
        System.out.println("Chochalate Syrup");
    }
}
