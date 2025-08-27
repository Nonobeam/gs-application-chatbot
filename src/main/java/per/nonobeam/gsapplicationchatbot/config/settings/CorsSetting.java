package per.nonobeam.gsapplicationchatbot.config.settings;

import lombok.Data;

import java.util.List;

@Data
public class CorsSetting {
  private List<String> allowCors;
}
