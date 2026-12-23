package id.server.auth;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class AdminCommand implements CommandExecutor {
    private final JavaCrackAuth plugin;

    public AdminCommand(JavaCrackAuth plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("jcauth.admin")) {
            sender.sendMessage(ChatColor.RED + "Kamu tidak punya izin!");
            return true;
        }
        if (args.length < 1) {
            sender.sendMessage(ChatColor.YELLOW + "Gunakan: /jcauth <reset|setpass|unregister|reload> <player> [password]");
            return true;
        }

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "reload":
                plugin.reloadConfig();
                plugin.loadUsersFile();
                sender.sendMessage(ChatColor.GREEN + "Konfigurasi JavaCrackAuth berhasil di-reload.");
                return true;

            case "reset":
            case "unregister":
                if (args.length < 2) {
                    sender.sendMessage(ChatColor.RED + "Masukkan nama player!");
                    return true;
                }
                String targetUnreg = args[1].toLowerCase();
                plugin.getUsersConfig().set("crack." + targetUnreg, null);
                plugin.saveUsersFile();
                sender.sendMessage(ChatColor.GREEN + "Akun Crack " + args[1] + " berhasil di-reset/dihapus.");
                return true;

            case "setpass":
                if (args.length < 3) {
                    sender.sendMessage(ChatColor.RED + "Gunakan: /jcauth setpass <player> <password_baru>");
                    return true;
                }
                String targetSet = args[1].toLowerCase();
                String newPass = args[2];
                plugin.getUsersConfig().set("crack." + targetSet + ".password", plugin.hashPassword(newPass));
                plugin.saveUsersFile();
                sender.sendMessage(ChatColor.GREEN + "Password untuk " + args[1] + " berhasil diubah.");
                return true;

            default:
                sender.sendMessage(ChatColor.YELLOW + "Sub-command tidak dikenal.");
                return true;
        }
    }
}
