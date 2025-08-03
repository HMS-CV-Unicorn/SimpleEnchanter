package io.saratoga.enchanter;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * /enchanter コマンドの実装クラス。
 * プレイヤーのオフハンドアイテムに任意のエンチャントを付与します。
 */
public class EnchanterCommand implements CommandExecutor {
    private final EnchanterPlugin plugin;

    /**
     * EnchanterCommandのコンストラクタ。
     * @param plugin プラグインのインスタンス
     */
    public EnchanterCommand(EnchanterPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length != 4 || !args[1].equalsIgnoreCase("add")) {
            sender.sendMessage(ChatColor.RED + "/enchanter <player> add <enchant> <level>");
            return true;
        }
        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            sender.sendMessage(ChatColor.RED + "プレイヤーが見つかりません。");
            return true;
        }
        String enchantName = args[2].toUpperCase();
        int level;
        try {
            level = Integer.parseInt(args[3]);
        } catch (NumberFormatException e) {
            sender.sendMessage(ChatColor.RED + "レベルは数字で指定してください。");
            return true;
        }
        Enchantment enchant = Enchantment.getByKey(org.bukkit.NamespacedKey.minecraft(enchantName.toLowerCase()));
        if (enchant == null) {
            sender.sendMessage(ChatColor.RED + "エンチャント名が無効です。");
            return true;
        }
        ItemStack offhand = target.getInventory().getItemInOffHand();
        if (offhand == null || offhand.getType().isAir()) {
            sender.sendMessage(ChatColor.RED + "プレイヤーのオフハンドにアイテムがありません。");
            return true;
        }
        offhand.addUnsafeEnchantment(enchant, level);
        sender.sendMessage(ChatColor.GREEN + "エンチャントを付与しました。");
        target.sendMessage(ChatColor.GOLD + "あなたのオフハンドアイテムに" + enchant.getKey().getKey() + " レベル" + level + "が付与されました。");
        return true;
    }
}
