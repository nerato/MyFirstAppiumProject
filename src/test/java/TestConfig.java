import org.aeonbits.owner.Config;

// Указываем, откуда загружать properties.
// "classpath:" означает, что файл будет искаться в папке resources.
@Config.Sources("classpath:config.properties")
public interface TestConfig extends Config {

    // Описываем методы, которые будут возвращать значения по ключам
    // Имя метода должно совпадать с именем ключа в файле

    String platformName();
    String automationName();
    String deviceName();
    String appPackage();
    String appActivity();
    String appiumUrl();
}