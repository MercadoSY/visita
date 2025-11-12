package gui;
import java.awt.Color;
import javax.swing.border.Border;
import java.awt.Font;
import java.awt.Insets;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

// Class para madali i set yung overall feel and looks ng application
class SetLooksAndFeels {
    
// Set yung images
    static String adminIcon = "/images/Logs Icon.png",
                  signInIcon = "/images/Time-In Icon.png",
                  signOutIcon = "/images/Time-out Icon.png",
                  backButtonIcon = "/images/Back Button.png",
                  backButtonAlt = "/images/Back Button Alt.png",
                  backButtonAltHighlight = "/images/Back Button Alt Highlight.png",
                  logo = "/images/Logo 100x100.png",
                  startpageBanner = "/images/Startpage Banner.png",
                  startpageButton = "/images/Startpage Button.png",
                  signBanner = "/images/Sign Banner.png",
                  passwordShowIcon = "/images/Password Show Icon.png",
                  passwordNoShowIcon = "/images/Password No Show Icon.png",
                  formlogsBanner = "/images/Form & Logs Banner.png"
                  ;
    
// Set yung overall theme color ng frames
    static Color themeColor = Color.decode("#3c509d");
    
// Set yung lighter color ng theme color.
    static double lighteningFactor = 0.2;
    static Color lighten = lighten(themeColor, lighteningFactor);
    
// Set yung highlighter color
    static double highlightFactor = 0.05;
    static Color highlight = lighten(themeColor, highlightFactor);
    
    
// Set yung looks ng mga components (Button, Text Border, Curve, etc)
    static void LooksAndFeels() {
        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatDarkLaf());
            UIManager.put("RootPane.background", themeColor);
            UIManager.put( "TextComponent.arc", 23 );
            UIManager.put( "Component.borderWidth", 0.8);
            UIManager.put( "Component.borderColor", Color.black);
            UIManager.put( "Component.focusWidth", 1);
            UIManager.put("Component.focusColor", themeColor);
            UIManager.put( "Button.arc", 999);
            UIManager.put("Button.borderColor", themeColor);
            UIManager.put( "TitlePane.buttonHoverBackground", new Color(255, 255, 255, 30));
            UIManager.put( "Component.arc", 999 );
            UIManager.put("Table.cellMargins", new Insets(10, 25, 10, 20));
            UIManager.put( "ScrollBar.trackArc", 999 );
            UIManager.put( "ScrollBar.thumbArc", 999 );
            UIManager.put( "ScrollBar.trackInsets", new Insets( 2, 4, 2, 4 ) );
            UIManager.put( "ScrollBar.thumbInsets", new Insets( 2, 2, 2, 2 ) );
            UIManager.put( "ScrollBar.track", lighten);
            UIManager.put( "TableHeader.font", new Font("Roboto", Font.BOLD, 16));
            UIManager.put( "TableHeader.cellMargins", new Insets( 15, 10, 15, 10));
            UIManager.put( "TableHeader.foreground", Color.WHITE);
            UIManager.put( "TableHeader.background", Color.decode("#383838"));
            UIManager.put("Table.selectionBackground", lighten);
            UIManager.put("ComboBox.buttonBackground", themeColor);
            UIManager.put("Component.arrowType", "triangle");
            UIManager.put("ComboBox.buttonArrowColor", Color.WHITE);
            UIManager.put("Button.disabledBackground", themeColor);
        } catch (UnsupportedLookAndFeelException ex) {
            Logger.getLogger(SetLooksAndFeels.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
// Method para ma lighten yung theme color
    static Color lighten(Color color, double factor) {
        int red = (int) Math.min(color.getRed() + 255 * factor, 255);
        int green = (int) Math.min(color.getGreen() + 255 * factor, 255);
        int blue = (int) Math.min(color.getBlue() + 255 * factor, 255);
        return new Color(red, green, blue);
    }
}