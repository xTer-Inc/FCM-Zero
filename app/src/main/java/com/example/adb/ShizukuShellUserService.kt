package com.example.adb

import kotlin.system.exitProcess

class ShizukuShellUserService : IShizukuShellService.Stub() {

    override fun destroy() {
        exitProcess(0)
    }

    override fun exec(command: String): String {
        return try {
            val process = ProcessBuilder("sh", "-c", command)
                .redirectErrorStream(true)
                .start()
            val output = process.inputStream.bufferedReader().use { it.readText() }.trim()
            val exitCode = process.waitFor()
            "$exitCode\n$output"
        } catch (t: Throwable) {
            "-1\n${t.message ?: "Command failed"}"
        }
    }
}
