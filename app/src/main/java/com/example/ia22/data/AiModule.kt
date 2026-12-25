package com.example.ia22.data

data class AiModule(
    val name: String,
    val description: String,
    val status: String
)

object ModuleRepository {
    val modules = listOf(
        AiModule(
            name = "AI23N_Build_HTML_Exec",
            description = "Zero-trust native script execution and HTML build pack with independent execution engine",
            status = "actif_zero_trust"
        ),
        AiModule(
            name = "IA_CLI_rList",
            description = "Interface terminal IA intelligente avec commandes OCR intégrées",
            status = "stable"
        ),
        AiModule(
            name = "IA_ProxyLauncher",
            description = "Lanceur hybride local/online avec proxy IA adaptatif",
            status = "intégré"
        ),
        AiModule(
            name = "IA_USB_RemoteAccess",
            description = "Détection USB, tunnel sécurisé Cloudflare/Ngrok, accès distant",
            status = "opérationnel"
        ),
        AiModule(
            name = "APK_WebView_IA",
            description = "APK Flutter avec interface IA intégrée locale/splash",
            status = "publié"
        ),
        AiModule(
            name = "VM_NETSECURE_IA.iso",
            description = "Système ISO bootable IA complet avec verrouillage et menu IA",
            status = "release_finale"
        )
    )
}
