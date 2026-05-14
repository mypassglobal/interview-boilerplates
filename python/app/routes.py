from fastapi import APIRouter, HTTPException

from app.models import EncodeRequest, EncodeResponse

router = APIRouter()


@router.post("/encode")
def encode(request: EncodeRequest) -> EncodeResponse:
    raise HTTPException(status_code=501, detail="Not implemented")
