import React from 'react';
import { useTranslation } from 'react-i18next';
import { Link, useNavigate } from 'react-router';
import { handleServerError, setYupDefaults } from 'app/common/utils';
import { useForm } from 'react-hook-form';
import { yupResolver } from '@hookform/resolvers/yup';
import { TransactionsDTO } from 'app/transactions/transactions-model';
import axios from 'axios';
import InputRow from 'app/common/input-row/input-row';
import useDocumentTitle from 'app/common/use-document-title';
import * as yup from 'yup';


function getSchema() {
  setYupDefaults();
  return yup.object({
    paymentId: yup.string().emptyToNull().max(255),
    accountId: yup.string().emptyToNull().uuid(),
    idempotencyId: yup.string().emptyToNull().max(255),
    transactionType: yup.string().emptyToNull().max(255),
    direction: yup.string().emptyToNull().max(255),
    amount: yup.string().emptyToNull().numeric(5, 2),
    status: yup.string().emptyToNull().max(255),
    transactionTime: yup.string().emptyToNull(),
    remark: yup.string().emptyToNull().max(255),
    channel: yup.string().emptyToNull().max(255),
    version: yup.number().integer().emptyToNull()
  });
}

export default function TransactionsAdd() {
  const { t } = useTranslation();
  useDocumentTitle(t('transactions.add.headline'));

  const navigate = useNavigate();

  const useFormResult = useForm({
    resolver: yupResolver(getSchema()),
  });

  const createTransactions = async (data: TransactionsDTO) => {
    window.scrollTo(0, 0);
    try {
      await axios.post('/api/transactionss', data);
      navigate('/transactionss', {
            state: {
              msgSuccess: t('transactions.create.success')
            }
          });
    } catch (error: any) {
      handleServerError(error, navigate, useFormResult.setError, t);
    }
  };

  return (<>
    <div className="d-flex flex-wrap mb-4">
      <h1 className="flex-grow-1">{t('transactions.add.headline')}</h1>
      <div>
        <Link to="/transactionss" className="btn btn-secondary">{t('transactions.add.back')}</Link>
      </div>
    </div>
    <form onSubmit={useFormResult.handleSubmit(createTransactions)} noValidate>
      <InputRow useFormResult={useFormResult} object="transactions" field="paymentId" />
      <InputRow useFormResult={useFormResult} object="transactions" field="accountId" />
      <InputRow useFormResult={useFormResult} object="transactions" field="idempotencyId" />
      <InputRow useFormResult={useFormResult} object="transactions" field="transactionType" />
      <InputRow useFormResult={useFormResult} object="transactions" field="direction" />
      <InputRow useFormResult={useFormResult} object="transactions" field="amount" />
      <InputRow useFormResult={useFormResult} object="transactions" field="status" />
      <InputRow useFormResult={useFormResult} object="transactions" field="transactionTime" type="timepicker" />
      <InputRow useFormResult={useFormResult} object="transactions" field="remark" />
      <InputRow useFormResult={useFormResult} object="transactions" field="channel" />
      <InputRow useFormResult={useFormResult} object="transactions" field="version" type="number" />
      <input type="submit" value={t('transactions.add.headline')} className="btn btn-primary mt-4" />
    </form>
  </>);
}
