package com.src.interfaces;

public interface InterfaceB {
    default void showMessage(){
        System.out.println("Message from interface B");
    }
}
