export interface CheckpointVO {
  id: string | number;
  name: string;
  code: string;
  type: number;
  inOut: string;
  leader: string;
  leaderTel: string;
  geo: string;
  status: string;
}

export interface CheckpointForm extends BaseEntity {
  id?: string | number;
  name?: string;
  code?: string;
  type?: number;
  inOut?: string;
  leader?: string;
  leaderTel?: string;
  geo?: string;
  status?: string;
}

export interface CheckpointQuery extends PageQuery {
  name?: string;
  type?: number;
  leader?: string;
  leaderTel?: string;
  tenantId?: string | undefined;
  params?: any;
}