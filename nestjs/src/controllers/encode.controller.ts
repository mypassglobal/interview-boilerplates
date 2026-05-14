import { Controller, NotImplementedException, Post, Body } from '@nestjs/common';
import { EncodeRequest } from '../models/encode-request.model';
import { EncodeResponse } from '../models/encode-response.model';

@Controller()
export class EncodeController {
  @Post('/encode')
  encode(@Body() encodeRequest: EncodeRequest): EncodeResponse {
    throw new NotImplementedException();
  }
}
