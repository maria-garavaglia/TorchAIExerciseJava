# ppt2json

POC: [Maria Garavaglia](mailto:maria.renie.garavaglia@gmail.com)

(Also available on [Github](https://github.com/maria-garavaglia/TorchAIExerciseJava))

This application takes in a Microsoft Powerpoint file and extracts the content within, outputting the data as JSON.

## Building/Running

Requires Java 17+ and Maven to run.

To build: `mvn clean package`

To run: `java -jar target/ppt2json-1.0-SNAPSHOT.jar path/to/file.pptx`

## Notes

* This uses Apache POI to load the file in a usable way, then converts the POI classes to JSON using custom Jackson serializers. I initially had my own `Slide`, `Shape`, etc. classes to handle the conversion, but it was getting cumbersome and the custom serializers can handle everything anyway.
* This currently only handles .pptx files, not .ppt or other formats. POI has an API to handle .ppt files, but the interfaces aren't completely compatible.
* I noticed a big drawback of parsing through a powerpoint like this: it's easy to lose context between bits of data. For example, the main image in the sample slide was made within powerpoint itself using simple shapes, lines, and text over a background image. The file format doesn't store all that information in a human-intuitive way, so at the moment there's no way to know what goes together in the JSON. Future development would need to address that, likely by either keeping position/rotation information for each object or storing an image of the full slide for context.
* I assumed this would be used as a library in a larger system, so I decided to not fuss too much over bootstrapping or packaging/distribution. For larger standalone projects, I typically use either jlink/jpackage or Spring Boot to make a more user-friendly startup process, along with argument parsing libraries for command line utilities.