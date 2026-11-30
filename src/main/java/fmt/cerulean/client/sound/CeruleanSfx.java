package fmt.cerulean.client.sound;

import org.lwjgl.openal.AL10;
import org.lwjgl.openal.AL11;
import org.lwjgl.openal.EXTEfx;

public class CeruleanSfx {
    public static boolean SFX_ENABLED = true;

    private static final int[] AUX_SLOTS = new int[2];
    private static final int[] EFFECTS = new int[2];
    private static final int[] FILTERS = new int[1];

    private static boolean isDreamscape = false;
    private static boolean isUnderwater = false;

    public static void setup() {
        if (!CeruleanSfx.SFX_ENABLED) {
            return;
        }

        for (int i = 0; i < 2; i++) {
            CeruleanSfx.AUX_SLOTS[i] = EXTEfx.alGenAuxiliaryEffectSlots();

            if (AL10.alGetError() != AL10.AL_NO_ERROR) {
                System.out.println("No sound in these dreams...");
                CeruleanSfx.SFX_ENABLED = false;
                return;
            }
        }

        for (int i = 0; i < 2; i++) {
            CeruleanSfx.EFFECTS[i] = EXTEfx.alGenEffects();
        }

        // Effect 0: reverb
        EXTEfx.alEffecti(CeruleanSfx.EFFECTS[0], EXTEfx.AL_EFFECT_TYPE, EXTEfx.AL_EFFECT_REVERB);
        EXTEfx.alEffectf(CeruleanSfx.EFFECTS[0], EXTEfx.AL_REVERB_DECAY_TIME, 2.0f);

        // Effect 1: underwater

        EXTEfx.alEffecti(CeruleanSfx.EFFECTS[1], EXTEfx.AL_EFFECT_TYPE, EXTEfx.AL_EFFECT_FLANGER);
//        EXTEfx.alEffecti(CeruleanSfx.EFFECTS[1], EXTEfx.AL_FLANGER_PHASE, 0);

        EXTEfx.alEffecti(CeruleanSfx.EFFECTS[1], EXTEfx.AL_FLANGER_WAVEFORM, EXTEfx.AL_FLANGER_WAVEFORM_SINUSOID);
        EXTEfx.alEffectf(CeruleanSfx.EFFECTS[1], EXTEfx.AL_FLANGER_RATE, 0.0125f);
        EXTEfx.alEffectf(CeruleanSfx.EFFECTS[1], EXTEfx.AL_FLANGER_FEEDBACK, -0.525f);
        EXTEfx.alEffectf(CeruleanSfx.EFFECTS[1], EXTEfx.AL_FLANGER_DELAY, 0.0015f);

        // Filter 0:
        CeruleanSfx.FILTERS[0] = EXTEfx.alGenFilters();

        EXTEfx.alFilteri(CeruleanSfx.FILTERS[0], EXTEfx.AL_FILTER_TYPE, EXTEfx.AL_FILTER_LOWPASS);

        // Init?
//        EXTEfx.alAuxiliaryEffectSloti(CeruleanSfx.AUX_SLOTS[0], EXTEfx.AL_EFFECTSLOT_EFFECT, CeruleanSfx.EFFECTS[0]);
//        EXTEfx.alAuxiliaryEffectSloti(CeruleanSfx.AUX_SLOTS[1], EXTEfx.AL_EFFECTSLOT_EFFECT, CeruleanSfx.EFFECTS[1]);
    }

    public static void applyTo(int pointer) {
        if (!SFX_ENABLED) {
            return;
        }

        if (isDreamscape) {
//            EXTEfx.alAuxiliaryEffectSloti(CeruleanSfx.AUX_SLOTS[0], EXTEfx.AL_EFFECTSLOT_EFFECT, CeruleanSfx.EFFECTS[0]);
            AL11.alSource3i(pointer, EXTEfx.AL_AUXILIARY_SEND_FILTER, CeruleanSfx.AUX_SLOTS[0], 0, 0);
        } else {
//            EXTEfx.alAuxiliaryEffectSloti(CeruleanSfx.AUX_SLOTS[0], EXTEfx.AL_EFFECTSLOT_EFFECT, EXTEfx.AL_EFFECT_NULL);
        }

        if (isUnderwater) {
            AL11.alSource3i(pointer, EXTEfx.AL_AUXILIARY_SEND_FILTER, CeruleanSfx.AUX_SLOTS[1], 1, CeruleanSfx.FILTERS[0]);
            AL11.alSourcei(pointer, EXTEfx.AL_DIRECT_FILTER, CeruleanSfx.FILTERS[0]);
        }
    }

    public static void updateIsInPlastic(boolean plastic) {
        isUnderwater = plastic;

        if (!SFX_ENABLED) {
            return;
        }

        if (isUnderwater) {
            EXTEfx.alAuxiliaryEffectSloti(CeruleanSfx.AUX_SLOTS[1], EXTEfx.AL_EFFECTSLOT_EFFECT, CeruleanSfx.EFFECTS[1]);

            float lowpass = 0.5f;
            EXTEfx.alFilterf(CeruleanSfx.FILTERS[0], EXTEfx.AL_LOWPASS_GAIN, lowpass);
            EXTEfx.alFilterf(CeruleanSfx.FILTERS[0], EXTEfx.AL_LOWPASS_GAINHF, 1 - lowpass);
        } else {
            EXTEfx.alAuxiliaryEffectSloti(CeruleanSfx.AUX_SLOTS[1], EXTEfx.AL_EFFECTSLOT_EFFECT, EXTEfx.AL_EFFECT_NULL);

            EXTEfx.alFilterf(CeruleanSfx.FILTERS[0], EXTEfx.AL_LOWPASS_GAIN, 1);
            EXTEfx.alFilterf(CeruleanSfx.FILTERS[0], EXTEfx.AL_LOWPASS_GAINHF, 1);
        }
    }

    public static void updateIsInDreamscape(boolean dreamscape) {
        isDreamscape = dreamscape;

        if (!SFX_ENABLED) {
            return;
        }

        if (isDreamscape) {
            EXTEfx.alAuxiliaryEffectSloti(CeruleanSfx.AUX_SLOTS[0], EXTEfx.AL_EFFECTSLOT_EFFECT, CeruleanSfx.EFFECTS[0]);
            EXTEfx.alEffectf(CeruleanSfx.EFFECTS[0], EXTEfx.AL_REVERB_DECAY_TIME, 2.0f);
        } else {
            EXTEfx.alAuxiliaryEffectSloti(CeruleanSfx.AUX_SLOTS[0], EXTEfx.AL_EFFECTSLOT_EFFECT, EXTEfx.AL_EFFECT_NULL);
        }
    }

    public static void close() {
        if (!CeruleanSfx.SFX_ENABLED) {
            return;
        }

        for (int p : AUX_SLOTS) {
            EXTEfx.alDeleteAuxiliaryEffectSlots(p);
        }

        for (int p : EFFECTS) {
            EXTEfx.alDeleteEffects(p);
        }

        for (int p : FILTERS) {
            EXTEfx.alDeleteFilters(p);
        }
    }
}
