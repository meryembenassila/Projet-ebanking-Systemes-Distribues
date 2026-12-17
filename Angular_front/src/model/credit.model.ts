
export interface CreditRequest {
  id?: number;
  reference?: string;
  amount: number;
  duration: number;
  clientId: string;
  channel: string;
  status?: string;
  motif?: string;
  submissionDate?: string;
  decisionDate?: string;
}
