package morph.avaritia.factory;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

public class GuiRecipeFactory extends GuiContainer {
    private static final ResourceLocation TABLE = new ResourceLocation("avaritia", "textures/gui/dire_crafting_gui.png");
    private static final ResourceLocation COMPRESSOR = new ResourceLocation("avaritia", "textures/gui/compressor.png");

    private final ContainerRecipeFactory factory;
    private GuiButton create;
    private GuiButton remove;
    private GuiTextField amountField;

    public GuiRecipeFactory(ContainerRecipeFactory factory) {
        super(factory);
        this.factory = factory;
        this.xSize = factory.compressor ? 176 : 238;
        this.ySize = factory.compressor ? 166 : 256;
    }

    @Override
    public void initGui() {
        super.initGui();
        boolean small = factory.compressor;
        create = addButton(new GuiButton(ContainerRecipeFactory.CREATE, guiLeft + (small ? 80 : 181), guiTop + (small ? 56 : 112),
                small ? 44 : 52, 20, I18n.format("gui.avaritia.recipe_factory.create")));
        remove = addButton(new GuiButton(ContainerRecipeFactory.REMOVE, guiLeft + (small ? 126 : 181), guiTop + (small ? 56 : 136),
                small ? 44 : 52, 20, I18n.format("gui.avaritia.recipe_factory.remove")));
        if (small) {
            Keyboard.enableRepeatEvents(true);
            amountField = new GuiTextField(0, fontRenderer, guiLeft + 8, guiTop + 57, 66, 18);
            amountField.setMaxStringLength(ContainerRecipeFactory.AMOUNT_LENGTH);
            amountField.setValidator(text -> text.matches("[0-9]*"));
            amountField.setText(String.valueOf(factory.getAmount()));
        }
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
        super.onGuiClosed();
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        mc.playerController.sendEnchantPacket(factory.windowId, button.id);
    }

    @Override
    protected void keyTyped(char typed, int key) throws IOException {
        if (amountField != null && key != Keyboard.KEY_ESCAPE && amountField.textboxKeyTyped(typed, key)) {
            sendAmount();
        } else if (amountField == null || !amountField.isFocused() || key == Keyboard.KEY_ESCAPE) {
            super.keyTyped(typed, key);
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) throws IOException {
        super.mouseClicked(mouseX, mouseY, button);
        if (amountField != null) {
            amountField.mouseClicked(mouseX, mouseY, button);
        }
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (amountField != null) {
            amountField.updateCursorCounter();
        }
    }

    private void sendAmount() {
        send(ContainerRecipeFactory.AMOUNT_RESET);
        for (char digit : amountField.getText().toCharArray()) {
            send(ContainerRecipeFactory.AMOUNT_DIGIT + digit - '0');
        }
    }

    private void send(int id) {
        factory.enchantItem(mc.player, id);
        mc.playerController.sendEnchantPacket(factory.windowId, id);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        create.enabled = factory.canCreate();
        remove.enabled = factory.canRemove();
        drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        if (amountField != null) {
            GlStateManager.disableLighting();
            amountField.drawTextBox();
        }
        renderHoveredToolTip(mouseX, mouseY);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        if (!factory.compressor) {
            return;
        }
        String title = I18n.format("tile.avaritia:recipe_factory_compressor.name");
        fontRenderer.drawString(title, (xSize - fontRenderer.getStringWidth(title)) / 2, 6, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(factory.compressor ? COMPRESSOR : TABLE);
        drawTexturedModalRect(guiLeft, guiTop, 0, 0, xSize, ySize);
    }
}
