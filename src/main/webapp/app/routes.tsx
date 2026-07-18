import React from 'react';
import { createBrowserRouter, RouterProvider } from 'react-router';
import App from "./app";
import Home from './home/home';
import TransactionsList from './transactions/transactions-list';
import TransactionsAdd from './transactions/transactions-add';
import TransactionsEdit from './transactions/transactions-edit';
import Error from './error/error';


export default function AppRoutes() {
  const router = createBrowserRouter([
    {
      element: <App />,
      children: [
        { path: '', element: <Home /> },
        { path: 'transactionss', element: <TransactionsList /> },
        { path: 'transactionss/add', element: <TransactionsAdd /> },
        { path: 'transactionss/edit/:transactionId', element: <TransactionsEdit /> },
        { path: 'error', element: <Error /> },
        { path: '*', element: <Error /> }
      ]
    }
  ]);

  return (
    <RouterProvider router={router} />
  );
}
