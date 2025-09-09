package ru.skillbranch.sbdelivery

import android.app.Application
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.request.crossfade
import coil3.svg.SvgDecoder
import dagger.hilt.android.HiltAndroidApp
import ru.skillbranch.sbdelivery.aop.LogClassMethods

@LogClassMethods
@HiltAndroidApp
class App : Application(), SingletonImageLoader.Factory {

    override fun onCreate() {
        super.onCreate()
        // https://coil-kt.github.io/coil/getting_started/
        newImageLoader(this)
    }

    override fun newImageLoader(context: PlatformContext): coil3.ImageLoader {
        return coil3.ImageLoader.Builder(context)
            .crossfade(true)
            .components {
                add(SvgDecoder.Factory())
            }
            .build()
    }
}