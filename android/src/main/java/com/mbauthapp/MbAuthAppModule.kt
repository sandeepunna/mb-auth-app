package com.mbauthapp

import com.facebook.react.bridge.ReactApplicationContext

class MbAuthAppModule(reactContext: ReactApplicationContext) :
  NativeMbAuthAppSpec(reactContext) {

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  companion object {
    const val NAME = NativeMbAuthAppSpec.NAME
  }
}
