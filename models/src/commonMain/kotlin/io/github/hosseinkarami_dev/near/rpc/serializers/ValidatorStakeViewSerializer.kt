package io.github.hosseinkarami_dev.near.rpc.serializers

import io.github.hosseinkarami_dev.near.rpc.serializers.BlindUnionSerializer
import io.github.hosseinkarami_dev.near.rpc.serializers.Variant
import io.github.hosseinkarami_dev.near.rpc.serializers.VariantKind
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.MapSerializer
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.serializer
import io.github.hosseinkarami_dev.near.rpc.models.ValidatorStakeView

object ValidatorStakeViewSerializer : KSerializer<ValidatorStakeView> {
    private val union: BlindUnionSerializer<ValidatorStakeView> = BlindUnionSerializer(
        serialName = "io.github.hosseinkarami_dev.near.rpc.models.ValidatorStakeView",
        variants = listOf(
            Variant(serialName = "V1", kind = VariantKind.DEFAULT, isInstance = { it is io.github.hosseinkarami_dev.near.rpc.models.ValidatorStakeView.V1 }, fullSerializer = serializer<io.github.hosseinkarami_dev.near.rpc.models.ValidatorStakeView.V1>() as KSerializer<Any?>, fields = listOf("account_id", "public_key", "stake", "validator_stake_struct_version")),
            Variant(serialName = "V2", kind = VariantKind.DEFAULT, isInstance = { it is io.github.hosseinkarami_dev.near.rpc.models.ValidatorStakeView.V2 }, fullSerializer = serializer<io.github.hosseinkarami_dev.near.rpc.models.ValidatorStakeView.V2>() as KSerializer<Any?>, fields = listOf("account_id", "pq_key_hash", "public_key", "stake", "validator_stake_struct_version"))
        )
    )

    override val descriptor = union.descriptor
    override fun serialize(encoder: Encoder, value: ValidatorStakeView) = union.serialize(encoder, value)
    override fun deserialize(decoder: Decoder): ValidatorStakeView = union.deserialize(decoder)
}
