import { Stack, Typography }  from "@mui/material";

/**
 * 빈 지출 내역 플레이스홀더
 */
export const PaymentNotFound = () => (
    <Stack>
        <img src="assets/receipt_icon_background.svg" width="80" height="80" />
        <Typography>아직 등록된 지출 내역이 없어요</Typography>
        <Typography>지출을 추가하고 소비 내역을 관리해 보세요.</Typography>
    </Stack>
)
