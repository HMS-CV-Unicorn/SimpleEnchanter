package io.saratoga.enchanter;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * Enchanterプラグインのメインクラス。
 * プラグインの有効化時にコマンドを登録します。
 */
public class EnchanterPlugin extends JavaPlugin {
    /**
     * デフォルトコンストラクタ。
     */
    public EnchanterPlugin() {
        super();
    }

    @Override
    public void onEnable() {
        this.getCommand("enchanter").setExecutor(new EnchanterCommand(this));
    }
}
