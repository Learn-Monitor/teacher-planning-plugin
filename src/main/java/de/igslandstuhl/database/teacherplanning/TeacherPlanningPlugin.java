package de.igslandstuhl.database.teacherplanning;

import de.igslandstuhl.database.plugins.Plugin;

public class TeacherPlanningPlugin extends Plugin {
    private TeacherPlanningPluginConfig config;

    @Override
    protected void onLoad() {
        config = new TeacherPlanningPluginConfig(this);
        getLogger().info("Example plugin loaded.");
    }

    @Override
    protected void onEnable() {}

    @Override
    protected void onDisable() {}

    @Override
    public TeacherPlanningPluginConfig getConfig() {
        return config;
    }
}