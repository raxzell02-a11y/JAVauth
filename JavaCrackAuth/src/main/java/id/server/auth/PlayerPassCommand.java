package id.server.auth;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PlayerPassCommand implements CommandExecutor {
    private final JavaCrackAuth plugin;

    public PlayerPassCommand(JavaCrackAuth plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Command ini hanya untuk player.");
            return true;
        }
        Player player = (Player) sender;
        if (args.length < 2) {
            player.sendMessage(ChatColor.YELLOW + "Gunakan: /gantipass <password_lama> <password_baru>");
            return true;
        }

        String lowerName = player.getName().toLowerCase();
        String savedHash = plugin.getUsersConfig().getString("crack." + lowerName + ".password", null);
        if (savedHash == null) {
            player.sendMessage(ChatColor.RED + "Akun kamu bukan akun Crack terdaftar.");
            return true;
        }

        if (!plugin.hashPassword(args[0]).equals(savedHash)) {
            player.sendMessage(ChatColor.RED + "Password lama salah!");
            return true;
        }

        plugin.getUsersConfig().set("crack." + lowerName + ".password", plugin.hashPassword(args[1]));
        plugin.saveUsersFile();
        player.sendMessage(ChatColor.GREEN + "Password berhasil diperbarui!");
        return true;
    }
}
