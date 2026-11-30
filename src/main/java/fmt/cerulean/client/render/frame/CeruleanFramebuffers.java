package fmt.cerulean.client.render.frame;

import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceFactory;

public class CeruleanFramebuffers {
	private static WindowLikeFramebuffer BUF_MainCopy1;
    private static WindowLikeFramebuffer BUF_MainCopy2;
	private static WindowLikeFramebuffer BUF_MainCopy_DepthIncipient;
    private static WindowLikeFramebuffer BUF_MainCopy_ColorIncipient;
	private static ScreenFramebuffer BUF_158x59;
	private static boolean init;

	public static void init(ResourceFactory resources) {
		if (BUF_158x59 != null) {
			BUF_158x59.delete();
		}
		if (BUF_MainCopy1 != null) {
			BUF_MainCopy1.delete();
		}
        if (BUF_MainCopy2 != null) {
            BUF_MainCopy2.delete();
        }

        if (BUF_MainCopy_DepthIncipient != null) {
            BUF_MainCopy_DepthIncipient.delete();
		}
        if (BUF_MainCopy_ColorIncipient != null) {
            BUF_MainCopy_ColorIncipient.delete();
		}

		BUF_158x59 = new ScreenFramebuffer(158, 59, resources);
		MinecraftClient client = MinecraftClient.getInstance();
		BUF_MainCopy1 = new WindowLikeFramebuffer(client.getWindow().getFramebufferWidth(), client.getWindow().getFramebufferHeight());
        BUF_MainCopy2 = new WindowLikeFramebuffer(client.getWindow().getFramebufferWidth(), client.getWindow().getFramebufferHeight());
        BUF_MainCopy_DepthIncipient = new WindowLikeFramebuffer(client.getWindow().getFramebufferWidth(), client.getWindow().getFramebufferHeight());
        BUF_MainCopy_ColorIncipient = new WindowLikeFramebuffer(client.getWindow().getFramebufferWidth(), client.getWindow().getFramebufferHeight());
		init = true;
	}

	public static void onMainWindowResized() {
		if (BUF_MainCopy1 != null) {
			BUF_MainCopy1.delete();
		}
        if (BUF_MainCopy2 != null) {
            BUF_MainCopy2.delete();
        }
        if (BUF_MainCopy_DepthIncipient != null) {
            BUF_MainCopy_DepthIncipient.delete();
		}

        if (BUF_MainCopy_ColorIncipient != null) {
            BUF_MainCopy_ColorIncipient.delete();
		}

		MinecraftClient client = MinecraftClient.getInstance();
		BUF_MainCopy1 = new WindowLikeFramebuffer(client.getWindow().getFramebufferWidth(), client.getWindow().getFramebufferHeight());
        BUF_MainCopy2 = new WindowLikeFramebuffer(client.getWindow().getFramebufferWidth(), client.getWindow().getFramebufferHeight());
        BUF_MainCopy_DepthIncipient = new WindowLikeFramebuffer(client.getWindow().getFramebufferWidth(), client.getWindow().getFramebufferHeight());
        BUF_MainCopy_ColorIncipient = new WindowLikeFramebuffer(client.getWindow().getFramebufferWidth(), client.getWindow().getFramebufferHeight());
	}

	private static void checkInit() {
		if (!init) {
			throw new IllegalStateException("Trying to use framebuffer before it was init!");
		}
	}

	public static ScreenFramebuffer get158x59() {
		checkInit();

		return BUF_158x59;
	}

	public static WindowLikeFramebuffer getMainCopy1() {
		checkInit();

		return BUF_MainCopy1;
	}

    public static WindowLikeFramebuffer getMainCopy2() {
        checkInit();

        return BUF_MainCopy2;
    }

    public static WindowLikeFramebuffer getMainCopy_DepthIncipient() {
		checkInit();

		return BUF_MainCopy_DepthIncipient;
	}

    public static WindowLikeFramebuffer getMainCopy_ColorIncipient() {
		checkInit();

		return BUF_MainCopy_ColorIncipient;
	}
}
