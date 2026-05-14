from pydantic import BaseModel, Field


class EncodeRequest(BaseModel):
    url: str


class EncodeResponse(BaseModel):
    short_url: str = Field(alias="shortUrl")

    model_config = {"populate_by_name": True}
