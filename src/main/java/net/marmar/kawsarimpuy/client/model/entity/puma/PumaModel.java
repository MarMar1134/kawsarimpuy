package net.marmar.kawsarimpuy.client.model.entity.puma;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.marmar.kawsarimpuy.client.model.entity.puma.PumaAnimations;
import net.marmar.kawsarimpuy.entity.puma.Puma;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class PumaModel<T extends Puma> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	//public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "pumamodel"), "main");
	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart tail;
	private final ModelPart legs;
	private final ModelPart left_back_leg;
	private final ModelPart right_back_leg;
	private final ModelPart left_front_leg;
	private final ModelPart right_front_leg;
	private final ModelPart head;
	private final ModelPart ears;

	public PumaModel(ModelPart root) {
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.tail = this.body.getChild("tail");
		this.legs = this.root.getChild("legs");
		this.left_back_leg = this.legs.getChild("left_back_leg");
		this.right_back_leg = this.legs.getChild("right_back_leg");
		this.left_front_leg = this.legs.getChild("left_front_leg");
		this.right_front_leg = this.legs.getChild("right_front_leg");
		this.head = this.root.getChild("head");
		this.ears = this.head.getChild("ears");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(-2.0F, 32.0F, -2.0F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, 5.0F));

		PartDefinition body_r1 = body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(21, 0).addBox(-1.0F, -3.5F, 1.5F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -13.0F, -5.0F, 1.5708F, 0.0F, 0.0F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(38, 0).addBox(-1.0F, -0.9833F, -0.5307F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -16.0F, 4.0F, 0.8727F, 0.0F, 0.0F));

		PartDefinition legs = root.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(2.0F, -5.0F, 2.0F));

		PartDefinition left_back_leg = legs.addOrReplaceChild("left_back_leg", CubeListBuilder.create().texOffs(38, 9).addBox(-1.5F, 0.0F, -1.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -9.0F, 6.0F));

		PartDefinition right_back_leg = legs.addOrReplaceChild("right_back_leg", CubeListBuilder.create().texOffs(38, 9).addBox(-0.5F, 0.0F, -0.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -9.0F, 5.0F));

		PartDefinition left_front_leg = legs.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(38, 9).addBox(-0.5F, -1.0F, -0.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -8.0F, -4.0F));

		PartDefinition right_front_leg = legs.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(38, 9).addBox(-0.5F, 0.0F, -1.5F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -9.0F, -3.0F));

		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -1.5F, -5.0F, 5.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 10).addBox(-1.5F, 0.5F, -6.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -17.0F, -3.0F));

		PartDefinition ears = head.addOrReplaceChild("ears", CubeListBuilder.create().texOffs(10, 10).addBox(0.0F, -20.5F, -7.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(10, 10).addBox(3.0F, -20.5F, -7.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 18.0F, 5.0F));

		return LayerDefinition.create(meshdefinition, 64, 32);
	}

	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch) {
		float newNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		float newHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

		this.head.yRot = newNetHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = newHeadPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void setupAnim(Puma entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.applyHeadRotation(netHeadYaw, headPitch);

		this.animate(entity.walkingAnimationState, PumaAnimations.WALK, ageInTicks);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		root().render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}
}