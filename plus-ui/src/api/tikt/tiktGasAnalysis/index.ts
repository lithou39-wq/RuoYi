import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TiktGasAnalysisVO, TiktGasAnalysisForm, TiktGasAnalysisQuery } from '@/api/tikt/tiktGasAnalysis/types';

/**
 * 查询气体分析数据列表
 * @param query
 * @returns {*}
 */

export const listTiktGasAnalysis = (query?: TiktGasAnalysisQuery): AxiosPromise<TiktGasAnalysisVO[]> => {
  return request({
    url: '/tikt/tiktGasAnalysis/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询气体分析数据详细
 * @param id
 */
export const getTiktGasAnalysis = (id: string | number): AxiosPromise<TiktGasAnalysisVO> => {
  return request({
    url: '/tikt/tiktGasAnalysis/' + id,
    method: 'get'
  });
};

/**
 * 新增气体分析数据
 * @param data
 */
export const addTiktGasAnalysis = (data: TiktGasAnalysisForm) => {
  return request({
    url: '/tikt/tiktGasAnalysis',
    method: 'post',
    data: data
  });
};

/**
 * 修改气体分析数据
 * @param data
 */
export const updateTiktGasAnalysis = (data: TiktGasAnalysisForm) => {
  return request({
    url: '/tikt/tiktGasAnalysis',
    method: 'put',
    data: data
  });
};

/**
 * 删除气体分析数据
 * @param id
 */
export const delTiktGasAnalysis = (id: string | number | Array<string | number>) => {
  return request({
    url: '/tikt/tiktGasAnalysis/' + id,
    method: 'delete'
  });
};

/**
 * 提交气体分析清单
 * @param data
 */
export const batchAddTiktGasAnalysis = (data: any) => {
  return request({
    url: 'tikt/tiktGasAnalysis/batchAdd',
    method: 'post',
    data: data
  });
};
