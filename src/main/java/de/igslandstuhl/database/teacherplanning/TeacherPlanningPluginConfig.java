package de.igslandstuhl.database.teacherplanning;

import de.igslandstuhl.database.plugins.config.BoolSetting;
import de.igslandstuhl.database.plugins.config.PluginConfig;
import de.igslandstuhl.database.plugins.config.PluginSetting;

public class TeacherPlanningPluginConfig extends PluginConfig<TeacherPlanningPlugin> {
    private final BoolSetting exampleSetting;

    private TeacherPlanningPluginConfig(TeacherPlanningPlugin plugin, BoolSetting exampleSetting) {
        super(plugin, new PluginSetting[] {exampleSetting});
        this.exampleSetting = exampleSetting;
    }
    TeacherPlanningPluginConfig(TeacherPlanningPlugin plugin) {
        this(plugin,
            new BoolSetting("example", "Example Setting", "Does nothing", false)
        );
    }

    public boolean isExample() {
        return exampleSetting.isEnabled();
    }
}
