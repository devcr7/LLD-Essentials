package org.example.design_patterns.creational.abstract_factory;

public class PlatformUIToolFactory {
    public static UIToolFactory getPlatFormUIToolFactory(PlatformType platformType) {
        switch (platformType) {
            case MAC -> {
                return new MacUIToolFactory();
            }
            case WINDOWS -> {
                return new WindowsUIToolFactory();
            }
        }
        return null;
    }
}
