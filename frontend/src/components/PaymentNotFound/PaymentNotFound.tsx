import { Box, Stack, Typography }  from "@mui/material";
import { AddPaymentButton } from "../buttons/AddPaymentButton";

const TARGET_SPACING_PIXEL = 16
const SPACING_UNIT_PIXEL = 4

/**
 * 빈 지출 내역 플레이스홀더
 */
export const PaymentNotFound = () => (
    <Box sx={{ height: '100%', alignContent: 'center', userSelect: 'none' }}>
        <Stack spacing={TARGET_SPACING_PIXEL / SPACING_UNIT_PIXEL}>
            <img style={{ alignSelf: 'center' }} src="assets/receipt_icon_background.svg" width="80" height="80" draggable={false} />
            <Typography variant="h2" sx={{ textAlign: 'center' }}>아직 등록된 지출 내역이 없어요</Typography>
            <Typography sx={{ textAlign: 'center' }}>지출을 추가하고 소비 내역을 관리해 보세요.</Typography>
            <Box sx={{ textAlign: 'center' }}>
                <AddPaymentButton />
            </Box>
        </Stack>
    </Box>
)
