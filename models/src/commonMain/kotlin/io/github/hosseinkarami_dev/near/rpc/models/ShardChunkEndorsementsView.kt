package io.github.hosseinkarami_dev.near.rpc.models

import kotlin.ULong
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 *  * Chunk endorsements of one shard, summed over its chunk validators.
 */
@Serializable
public data class ShardChunkEndorsementsView(
  /**
   *  * Number of chunk endorsements expected for this shard: one per chunk validator per block,
   * including blocks that miss the shard's chunk.
   *  * Minimum: 0.0
   *  * Format: uint64
   */
  @SerialName("num_expected_endorsements")
  public val numExpectedEndorsements: ULong,
  /**
   *  * Number of chunk endorsements the blocks recorded for this shard.
   *  * Minimum: 0.0
   *  * Format: uint64
   */
  @SerialName("num_produced_endorsements")
  public val numProducedEndorsements: ULong,
  @SerialName("shard_id")
  public val shardId: ShardId,
)
