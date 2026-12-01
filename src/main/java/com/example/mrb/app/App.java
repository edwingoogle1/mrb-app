package com.example.mrb.app;

import com.example.mrb.common.CommonInfo;
import com.example.mrb.common.TextUtils;
import com.example.mrb.greeting.GreetingInfo;
import com.example.mrb.greeting.GreetingService;

public class App {
    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "";
        System.out.println(TextUtils.banner(new GreetingService().greet(name)));
        System.out.println();
        System.out.println("Built from:");
        System.out.println("  mrb-app      " + App.class.getPackage().getImplementationVersion());
        System.out.println("  mrb-greeting " + GreetingInfo.version());
        System.out.println("  mrb-common   " + CommonInfo.version());
    }
}
