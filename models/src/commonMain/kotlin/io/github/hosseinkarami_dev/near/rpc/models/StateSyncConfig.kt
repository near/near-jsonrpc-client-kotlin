package io.github.hosseinkarami_dev.near.rpc.models

import kotlin.Int
import kotlin.ULong
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class StateSyncConfig(
  @SerialName("concurrency")
  public val concurrency: SyncConcurrency? = null,
  /**
   *  * `none` value disables state dump to external storage.
   */
  @SerialName("dump")
  public val dump: DumpConfig? = null,
  /**
   *  * Zstd compression level for state parts.
   *  * Format: int32
   */
  @SerialName("parts_compression_lvl")
  public val partsCompressionLvl: Int? = 1,
  /**
   *  * A syncing node restarts from epoch sync when a verified height is more than
   * `epoch_length + stale_sync_hash_threshold` blocks above its sync hash.
   * During state sync the node can verify blocks only up to the end of the
   * epoch after its sync hash's epoch, so networks with short epochs must set
   * a lower value. Mainnet and testnet do not need to change it.
   *  * Minimum: 0.0
   *  * Format: uint64
   */
  @SerialName("stale_sync_hash_threshold")
  public val staleSyncHashThreshold: ULong? = 100.toULong(),
  @SerialName("sync")
  public val sync: SyncConfig? = null,
)
