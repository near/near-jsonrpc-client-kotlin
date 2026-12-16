package io.github.hosseinkarami_dev.near.rpc.models

import io.github.hosseinkarami_dev.near.rpc.serializers.ValidatorStakeViewSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable(with = ValidatorStakeViewSerializer::class)
public sealed class ValidatorStakeView {
  @Serializable
  public data class V1(
    @SerialName("account_id")
    public val accountId: AccountId,
    @SerialName("public_key")
    public val publicKey: PublicKey,
    @SerialName("stake")
    public val stake: NearToken,
    /**
     *  * Possible values: V1
     */
    @SerialName("validator_stake_struct_version")
    public val validatorStakeStructVersion: ValidatorStakeStructVersion,
  ) : ValidatorStakeView() {
    /**
     *  * Possible values: V1
     */
    @Serializable
    public enum class ValidatorStakeStructVersion {
      @SerialName("V1")
      V1,
    }
  }

  @Serializable
  public data class V2(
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
    /**
     *  * Possible values: V2
     */
    @SerialName("validator_stake_struct_version")
    public val validatorStakeStructVersion: ValidatorStakeStructVersion,
  ) : ValidatorStakeView() {
    /**
     *  * Possible values: V2
     */
    @Serializable
    public enum class ValidatorStakeStructVersion {
      @SerialName("V2")
      V2,
    }
  }
}
