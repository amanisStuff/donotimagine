/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilities.imageFilters;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 *
 * @author Amani Kherraz
 */
public class FilterFactory {

    public static List<String> getAvailableFilters() {
        return Stream.of(ImageFilterTypes.values()).map(ImageFilterTypes::name).collect(Collectors.toList());
    }

    public static ImageFilter createfilter(ImageFilterTypes filterType) {
        switch (filterType) {
            case BLUR:
                return new BlurFilter();
            case EDGEDETECTION:
                return new EdgeDetectionFilter();
            case BRIGHTNESS:
                return new BrightnessFilter();
            case CONTRAST:
                return new ContrastFilter();
            case SATURATION:
                return new SaturationFilter();
            default:
                throw new AssertionError("there is not such filters");
        }
    }
}
