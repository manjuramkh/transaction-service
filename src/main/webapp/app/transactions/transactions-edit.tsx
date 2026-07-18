import React, { useEffect } from 'react';
import { useTranslation } from 'react-i18next';
import { Link, useNavigate, useParams } from 'react-router';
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

export default function TransactionsEdit() {
  const { t } = useTranslation();
  useDocumentTitle(t('transactions.edit.headline'));

  const navigate = useNavigate();
  const params = useParams();
  const currentTransactionId = params.transactionId!;

  const useFormResult = useForm({
    resolver: yupResolver(getSchema()),
  });

  const prepareForm = async () => {
    try {
      const data = (await axios.get('/api/transactionss/' + currentTransactionId)).data;
      useFormResult.reset(data);
    } catch (error: any) {
      handleServerError(error, navigate);
    }
  };

  useEffect(() => {
    prepareForm();
  }, []);

  const updateTransactions = async (data: TransactionsDTO) => {
    window.scrollTo(0, 0);
    try {
      await axios.put('/api/transactionss/' + currentTransactionId, data);
      navigate('/transactionss', {
            state: {
              msgSuccess: t('transactions.update.success')
            }
          });
    } catch (error: any) {
      handleServerError(error, navigate, useFormResult.setError, t);
    }
  };

  return (<>
    <div className="d-flex flex-wrap mb-4">
      <h1 className="flex-grow-1">{t('transactions.edit.headline')}</h1>
      <div>
        <Link to="/transactionss" className="btn btn-secondary">{t('transactions.edit.back')}</Link>
      </div>
    </div>
    <form onSubmit={useFormResult.handleSubmit(updateTransactions)} noValidate>
      <input type="submit" value={t('transactions.edit.headline')} className="btn btn-primary mt-4 mb-4" />
      <InputRow useFormResult={useFormResult} object="transactions" field="transactionId" disabled={true} />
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
      <input type="submit" value={t('transactions.edit.headline')} className="btn btn-primary mt-4" />
    </form>
  </>);
}
