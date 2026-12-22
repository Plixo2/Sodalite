package io.github.plixo2.sodalite.category.mouse;

import io.github.plixo2.sodalite.memory.BitMask;
import org.intellij.lang.annotations.MagicConstant;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/// Annotation and values for a combination of mouse buttons, one bit per button.
/// See [MouseButton] for the numbers of single buttons
///
/// @see Mouse#isPressed
/// @see MouseButton
/// @sdlAPI SDL_MouseButtonFlags
@MagicConstant(flagsFromClass = MouseButtonFlags.class)
@Retention(RetentionPolicy.CLASS)
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
public @interface MouseButtonFlags {

    /// @sdlAPI SDL_BUTTON_LMASK
    int LEFT = 1 << (MouseButton.LEFT - 1);
    /// @sdlAPI SDL_BUTTON_MMASK
    int MIDDLE = 1 << (MouseButton.MIDDLE - 1);
    /// @sdlAPI SDL_BUTTON_RMASK
    int RIGHT = 1 << (MouseButton.RIGHT - 1);
    /// @sdlAPI SDL_BUTTON_X1MASK
    int X1 = 1 << (MouseButton.X1 - 1);
    /// @sdlAPI SDL_BUTTON_X2MASK
    int X2 = 1 << (MouseButton.X2 - 1);

    BitMask.Int MASK = BitMask.ofInt(MouseButtonFlags.class);

}
