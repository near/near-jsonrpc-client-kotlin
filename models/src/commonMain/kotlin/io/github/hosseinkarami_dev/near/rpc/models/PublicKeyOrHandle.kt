package io.github.hosseinkarami_dev.near.rpc.models

import kotlin.String
import kotlin.jvm.JvmInline
import kotlinx.serialization.Serializable

/**
 *  * A public key, or its handle as listed by `view_access_key_list`, e.g. `ml-dsa-65-hash:...`.
 */
@Serializable
@JvmInline
public value class PublicKeyOrHandle(
  public val `value`: String,
)
