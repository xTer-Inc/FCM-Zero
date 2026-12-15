package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.AppStrings
import com.example.ui.components.GlowingPillButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.theme.LocalLiquidPalette
import java.io.File
import java.io.FileOutputStream

const val BANK_BIN = "970422"
const val BANK_ACCOUNT_NO = "0394783249"
const val BANK_ACCOUNT_NAME = "TRAN HUNG NGUYEN"

data class TransferAppOption(
    val packageName: String?,
    val displayName: String,
    val subtitle: String
)

val TRANSFER_APP_OPTIONS: List<TransferAppOption> = listOf(
    TransferAppOption("com.mservice.momotransfer", "MoMo", "Ví điện tử MoMo"),
    TransferAppOption("vn.com.vng.zalopay", "ZaloPay", "Ví điện tử ZaloPay"),
    TransferAppOption("com.mbmobile", "MB Bank", "Ngân hàng Quân Đội"),
    TransferAppOption("com.VCB", "Vietcombank", "VCB Digibank"),
    TransferAppOption("com.vietinbank.ipay", "VietinBank", "VietinBank iPay"),
    TransferAppOption("vn.com.techcombank.bb.app", "Techcombank", "Techcombank Mobile"),
    TransferAppOption("com.vnpay.bidv", "BIDV", "BIDV SmartBanking"),
    TransferAppOption("mobile.acb.com.vn", "ACB", "ACB ONE"),
    TransferAppOption("com.tpb.mb.gprsandroid", "TPBank", "TPBank Mobile"),
    TransferAppOption("com.vnpay.vpbankonline", "VPBank", "VPBank NEO"),
    TransferAppOption(null, "Chia sẻ QR sang App khác", "System Share (Messenger, Zalo, Gmail...)")
)

fun saveQrToCacheAndGetUri(context: android.content.Context): Uri? {
    return runCatching {
        val bitmap = android.graphics.BitmapFactory.decodeResource(context.resources, R.drawable.qr_bank)
            ?: return@runCatching null
        val cacheDir = File(context.cacheDir, "qr_share").apply { mkdirs() }
        val file = File(cacheDir, "fcm_zero_qr_transfer.png")
        FileOutputStream(file).use { out ->
            bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, out)
        }
        FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
    }.getOrNull()
}

fun saveQrBitmapToGallery(context: android.content.Context): Boolean {
    return runCatching {
        val bitmap = android.graphics.BitmapFactory.decodeResource(context.resources, R.drawable.qr_bank)
            ?: return@runCatching false
        val filename = "fcm_zero_qr_${System.currentTimeMillis()}.png"
        val values = android.content.ContentValues().apply {
            put(android.provider.MediaStore.Images.Media.DISPLAY_NAME, filename)
            put(android.provider.MediaStore.Images.Media.MIME_TYPE, "image/png")
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                put(android.provider.MediaStore.Images.Media.RELATIVE_PATH, android.os.Environment.DIRECTORY_PICTURES)
            }
        }
        val uri = context.contentResolver.insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
            ?: return@runCatching false
        context.contentResolver.openOutputStream(uri)?.use { out ->
            bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, out)
        }
        true
    }.getOrDefault(false)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonateScreen(
    strings: AppStrings,
    onSaveQrToGallery: () -> Unit,
    onShowMessage: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalLiquidPalette.current
    val context = LocalContext.current
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current
    var showBankSheet by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 560.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            LiquidGlassCard(
                elevated = true,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = strings.donateTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = strings.donateMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.subtleText,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(palette.accentCyan.copy(alpha = 0.12f))
                            .border(
                                width = 1.dp,
                                color = palette.accentCyan.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clickable {
                                clipboard.setText(AnnotatedString(BANK_ACCOUNT_NO))
                                onShowMessage(strings.copiedAccountToast)
                            }
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = strings.accountInfoBanner,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.accentCyan,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Filled.ContentCopy,
                            contentDescription = BANK_ACCOUNT_NO,
                            tint = palette.accentCyan,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Image(
                        painter = painterResource(id = R.drawable.qr_bank),
                        contentDescription = "VietQR $BANK_ACCOUNT_NAME",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxWidth(0.84f)
                            .aspectRatio(0.8f)
                            .clip(RoundedCornerShape(20.dp))
                            .border(
                                width = 1.5.dp,
                                color = Color.White.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(20.dp)
                            )
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    GlowingPillButton(
                        text = strings.quickTransferButton,
                        onClick = { showBankSheet = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("quick_transfer_button")
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = onSaveQrToGallery,
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("save_qr_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Download,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = strings.saveQrButton,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = strings.copyrightFooter,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("copyright_footer")
            )

            Spacer(modifier = Modifier.height(100.dp))
        }
    }

    if (showBankSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showBankSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 20.dp)
            ) {
                Text(
                    text = strings.bankSelectorTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.bankSelectorSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.subtleText
                )
                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(TRANSFER_APP_OPTIONS, key = { it.displayName }) { appOpt ->
                        LiquidGlassCard(
                            cornerRadius = 16.dp,
                            onClick = {
                                showBankSheet = false
                                val qrUri = saveQrToCacheAndGetUri(context)
                                if (qrUri == null) {
                                    onShowMessage(strings.openBankAppErrorToast)
                                    return@LiquidGlassCard
                                }
                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "image/png"
                                    putExtra(Intent.EXTRA_STREAM, qrUri)
                                    putExtra(Intent.EXTRA_TEXT, "STK: $BANK_ACCOUNT_NO ($BANK_ACCOUNT_NAME - MB Bank)\nNội dung: Ung ho FCM Zero xTer")
                                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                    appOpt.packageName?.let { pkg ->
                                        setPackage(pkg)
                                    }
                                }
                                val launched = runCatching {
                                    if (appOpt.packageName != null) {
                                        // Try direct package intent first
                                        context.startActivity(
                                            Intent(shareIntent).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        )
                                    } else {
                                        context.startActivity(
                                            Intent.createChooser(shareIntent, "Chia sẻ QR chuyển khoản").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        )
                                    }
                                    true
                                }.getOrElse {
                                    // Fallback to general chooser if specific package is not installed
                                    runCatching {
                                        val chooser = Intent.createChooser(
                                            Intent(Intent.ACTION_SEND).apply {
                                                type = "image/png"
                                                putExtra(Intent.EXTRA_STREAM, qrUri)
                                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                            },
                                            "Chia sẻ QR chuyển khoản"
                                        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                        context.startActivity(chooser)
                                        true
                                    }.getOrDefault(false)
                                }

                                if (!launched) {
                                    onShowMessage(strings.openBankAppErrorToast)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("transfer_app_${appOpt.displayName}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(palette.accentCyan.copy(alpha = 0.16f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = if (appOpt.packageName != null) Icons.Filled.AccountBalance else Icons.Filled.Share,
                                        contentDescription = appOpt.displayName,
                                        tint = palette.accentCyan,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = appOpt.displayName,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = appOpt.subtitle,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.subtleText
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                    contentDescription = null,
                                    tint = palette.subtleText,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
