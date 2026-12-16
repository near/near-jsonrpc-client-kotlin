package io.github.hosseinkarami_dev.near.rpc.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class ValidatorStakeViewV2(
  @SerialName("account_id")
  public val accountId: AccountId,
  /**
   *  * Hash of the validator's ML-DSA-65 public key.
   */
  @SerialName("pq_key_hash")
  public val pqKeyHash: MlDsa65PublicKeyHandle,
  @SerialName("public_key")
  public val publicKey: PublicKey,
  @SerialName("stake")
  public val stake: NearToken,
)
