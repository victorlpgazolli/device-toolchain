package dev.victorlpgazolli.devicetoolchain.data.source

import dev.victorlpgazolli.devicetoolchain.data.source.local.DevicesLocalDataSource
import org.kodein.di.DI
import org.kodein.di.bindProvider

val dataSourceModule = DI.Module("dataSourceModule") {
   bindProvider<DeviceDataSource> {
//       DevicesRemoteDataSource()
       DevicesLocalDataSource()
   }
}