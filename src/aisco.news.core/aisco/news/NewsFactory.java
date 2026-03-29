package aisco.news;

import aisco.news.core.News;
import java.lang.reflect.Constructor;
import java.util.logging.Logger;

public class NewsFactory {
    private static final Logger LOGGER = Logger.getLogger(NewsFactory.class.getName());

    public NewsFactory() {}

    public static News createNews(String fullyQualifiedName, Object... base) {
        News record = null;
        try {
            Class<?> clz = Class.forName(fullyQualifiedName);
            Constructor<?> constructor = clz.getDeclaredConstructors()[0];
            record = (News) constructor.newInstance(base);
        } catch (IllegalArgumentException e) {
            LOGGER.severe("Failed to create instance of News.");
            LOGGER.severe("Given FQN: " + fullyQualifiedName);
            LOGGER.severe("Failed to run: Check your constructor argument");
            System.exit(20);
        } catch (ClassCastException e) {
            LOGGER.severe("Failed to create instance of News.");
            LOGGER.severe("Given FQN: " + fullyQualifiedName);
            LOGGER.severe("Failed to cast the object");
            System.exit(30);
        } catch (ClassNotFoundException e) {
            LOGGER.severe("Failed to create instance of News.");
            LOGGER.severe("Given FQN: " + fullyQualifiedName);
            LOGGER.severe("Class not Found");
            System.exit(40);
        } catch (Exception e) {
            LOGGER.severe("Failed to create instance of News.");
            LOGGER.severe("Given FQN: " + fullyQualifiedName);
            System.exit(50);
        }
        return record;
    }
}
