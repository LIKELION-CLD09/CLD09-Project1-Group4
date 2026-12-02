import Button from "@mui/material/Button"
import Add from "@mui/icons-material/Add";

export const AddPaymentButton = () => (
    <Button
        variant="contained"
        startIcon={<Add />}
        onClick={() => {
        // TODO: 지출 추가 모달 열기
        }}
    >
        지출 추가
    </Button>
)
