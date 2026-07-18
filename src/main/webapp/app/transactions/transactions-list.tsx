import React, { useEffect, useState } from 'react';
import { useTranslation } from 'react-i18next';
import { Link, useNavigate } from 'react-router';
import { handleServerError } from 'app/common/utils';
import { TransactionsDTO } from 'app/transactions/transactions-model';
import axios from 'axios';
import useDocumentTitle from 'app/common/use-document-title';


export default function TransactionsList() {
  const { t } = useTranslation();
  useDocumentTitle(t('transactions.list.headline'));

  const [transactionses, setTransactionses] = useState<TransactionsDTO[]>([]);
  const navigate = useNavigate();

  const getAllTransactionses = async () => {
    try {
      const response = await axios.get('/api/transactionss');
      setTransactionses(response.data);
    } catch (error: any) {
      handleServerError(error, navigate);
    }
  };

  const confirmDelete = async (transactionId: string) => {
    if (!confirm(t('delete.confirm'))) {
      return;
    }
    try {
      await axios.delete('/api/transactionss/' + transactionId);
      navigate('/transactionss', {
            state: {
              msgInfo: t('transactions.delete.success')
            }
          });
      getAllTransactionses();
    } catch (error: any) {
      handleServerError(error, navigate);
    }
  };

  useEffect(() => {
    getAllTransactionses();
  }, []);

  return (<>
    <div className="d-flex flex-wrap mb-4">
      <h1 className="flex-grow-1">{t('transactions.list.headline')}</h1>
      <div>
        <Link to="/transactionss/add" className="btn btn-primary ms-2">{t('transactions.list.createNew')}</Link>
      </div>
    </div>
    {!transactionses || transactionses.length === 0 ? (
    <div>{t('transactions.list.empty')}</div>
    ) : (
    <div className="table-responsive">
      <table className="table table-striped table-hover align-middle">
        <thead>
          <tr>
            <th scope="col">{t('transactions.transactionId.label')}</th>
            <th scope="col">{t('transactions.paymentId.label')}</th>
            <th scope="col">{t('transactions.accountId.label')}</th>
            <th scope="col">{t('transactions.idempotencyId.label')}</th>
            <th scope="col">{t('transactions.transactionType.label')}</th>
            <th scope="col">{t('transactions.direction.label')}</th>
            <th scope="col">{t('transactions.amount.label')}</th>
            <th scope="col">{t('transactions.status.label')}</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {transactionses.map((transactions) => (
          <tr key={transactions.transactionId}>
            <td>{transactions.transactionId}</td>
            <td>{transactions.paymentId}</td>
            <td>{transactions.accountId}</td>
            <td>{transactions.idempotencyId}</td>
            <td>{transactions.transactionType}</td>
            <td>{transactions.direction}</td>
            <td>{transactions.amount}</td>
            <td>{transactions.status}</td>
            <td>
              <div className="float-end text-nowrap">
                <Link to={'/transactionss/edit/' + transactions.transactionId} className="btn btn-sm btn-secondary">{t('transactions.list.edit')}</Link>
                <span> </span>
                <button type="button" onClick={() => confirmDelete(transactions.transactionId!)} className="btn btn-sm btn-secondary">{t('transactions.list.delete')}</button>
              </div>
            </td>
          </tr>
          ))}
        </tbody>
      </table>
    </div>
    )}
  </>);
}
