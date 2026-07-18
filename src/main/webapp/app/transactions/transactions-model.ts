export class TransactionsDTO {

  constructor(data:Partial<TransactionsDTO>) {
    Object.assign(this, data);
  }

  transactionId?: string|null;
  paymentId?: string|null;
  accountId?: string|null;
  idempotencyId?: string|null;
  transactionType?: string|null;
  direction?: string|null;
  amount?: string|null;
  status?: string|null;
  transactionTime?: string|null;
  remark?: string|null;
  channel?: string|null;
  version?: number|null;

}
