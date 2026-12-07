package io.github.alexzhirkevich.cupertino.build

import com.android.build.api.dsl.CompileSdkSpec

fun CompileSdkSpec.cupertinoCompileSdk() = release(37) {
        minorApiLevel = 2
    }
