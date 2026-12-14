package com.example.adb;

interface IShizukuShellService {
    void destroy() = 16777114;
    String exec(String command) = 1;
}
