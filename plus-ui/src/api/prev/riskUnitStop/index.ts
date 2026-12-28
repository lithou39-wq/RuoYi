import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RiskUnitStopVO, RiskUnitStopForm, RiskUnitStopQuery } from '@/api/prev/riskUnitStop/types';

/**
 * 查询停用/检修记录列表
 * @param query
 * @returns {*}
 */

export const listRiskUnitStop = (query?: RiskUnitStopQuery): AxiosPromise<RiskUnitStopVO[]> => {
  return request({
    url: '/prev/riskUnitStop/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询停用/检修记录列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllRiskUnitStop = (query?: RiskUnitStopQuery): AxiosPromise<RiskUnitStopVO[]> => {
  return request({
    url: '/prev/riskUnitStop/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询停用/检修记录详细
 * @param id
 */
export const getRiskUnitStop = (id: string | number): AxiosPromise<RiskUnitStopVO> => {
  return request({
    url: '/prev/riskUnitStop/' + id,
    method: 'get'
  });
};

/**
 * 新增停用/检修记录
 * @param data
 */
export const addRiskUnitStop = (data: RiskUnitStopForm) => {
  return request({
    url: '/prev/riskUnitStop',
    method: 'post',
    data: data
  });
};

/**
 * 修改停用/检修记录
 * @param data
 */
export const updateRiskUnitStop = (data: RiskUnitStopForm) => {
  return request({
    url: '/prev/riskUnitStop',
    method: 'put',
    data: data
  });
};

/**
 * 删除停用/检修记录
 * @param id
 */
export const delRiskUnitStop = (id: string | number | Array<string | number>) => {
  return request({
    url: '/prev/riskUnitStop/' + id,
    method: 'delete'
  });
};
